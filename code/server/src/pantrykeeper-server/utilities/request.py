class Request():
    def __init__(self, responseType, content, responseCode):
        self.response_type = responseType
        self.content = content
        self.response_code = responseCode

    # handle_request():
    #     if()