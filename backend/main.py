"""SWIFT ride API: a small in-memory FastAPI service for API testing practice.

Run:  uvicorn main:app --reload --port 8000   (from the backend/ folder)
Docs: http://127.0.0.1:8000/docs
"""
from datetime import datetime, timezone
from enum import Enum
from itertools import count
from typing import Dict, List

from fastapi import FastAPI, HTTPException, status
from fastapi.responses import JSONResponse
from pydantic import BaseModel

app = FastAPI(title="SWIFT Ride API", version="1.0.0")

MAX_LOCATION_LENGTH = 100


class RideStatus(str, Enum):
    CONFIRMED = "CONFIRMED"
    CANCELLED = "CANCELLED"


class RideRequest(BaseModel):
    pickup: str = ""
    drop: str = ""


class Ride(BaseModel):
    id: int
    pickup: str
    drop: str
    status: RideStatus
    createdAt: str


_rides: Dict[int, Ride] = {}
_ids = count(1)


def validate(pickup: str, drop: str):
    """Same rules as the Android app's RideValidator, plus a length limit."""
    pickup, drop = (pickup or "").strip(), (drop or "").strip()
    if not pickup:
        return "Enter a pickup location"
    if not drop:
        return "Enter a drop location"
    if pickup.lower() == drop.lower():
        return "Pickup and drop can't be the same"
    if len(pickup) > MAX_LOCATION_LENGTH or len(drop) > MAX_LOCATION_LENGTH:
        return f"Locations must be {MAX_LOCATION_LENGTH} characters or fewer"
    return None


@app.get("/health")
def health():
    return {"status": "ok"}


@app.post("/rides", status_code=status.HTTP_201_CREATED, response_model=Ride)
def book_ride(req: RideRequest):
    error = validate(req.pickup, req.drop)
    if error:
        return JSONResponse(status_code=422, content={"detail": error})
    ride = Ride(
        id=next(_ids),
        pickup=req.pickup.strip(),
        drop=req.drop.strip(),
        status=RideStatus.CONFIRMED,
        createdAt=datetime.now(timezone.utc).isoformat(),
    )
    _rides[ride.id] = ride
    return ride


@app.get("/rides", response_model=List[Ride])
def list_rides():
    return list(_rides.values())


@app.get("/rides/{ride_id}", response_model=Ride)
def get_ride(ride_id: int):
    ride = _rides.get(ride_id)
    if ride is None:
        raise HTTPException(status_code=404, detail="Ride not found")
    return ride


@app.delete("/rides/{ride_id}", response_model=Ride)
def cancel_ride(ride_id: int):
    ride = _rides.get(ride_id)
    if ride is None:
        raise HTTPException(status_code=404, detail="Ride not found")
    if ride.status == RideStatus.CANCELLED:
        raise HTTPException(status_code=409, detail="Ride is already cancelled")
    ride.status = RideStatus.CANCELLED
    return ride
