from enum import Enum


class ResponseCode(Enum):
    success = 200
    info_not_found = 404
    server_error = 500
