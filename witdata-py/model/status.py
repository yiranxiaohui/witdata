from enum import IntEnum


class Status(IntEnum):
    SUCCESS = 200
    ERROR = 500
    SERVICE_UNAVAILABLE = 503