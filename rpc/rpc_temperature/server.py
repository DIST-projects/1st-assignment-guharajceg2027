from xmlrpc.server import SimpleXMLRPCServer

def celsius_to_fahrenheit(c):
    return (c * 9 / 5) + 32

def fahrenheit_to_celsius(f):
    return (f - 32) * 5 / 9

server = SimpleXMLRPCServer(("0.0.0.0", 8000), allow_none=True)
print("RPC Temperature Server running on port 8000")

server.register_function(celsius_to_fahrenheit)
server.register_function(fahrenheit_to_celsius)

server.serve_forever()
