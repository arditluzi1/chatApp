# chatapp

websocket chat built with spring boot. uses stomp over sockjs.

## run it

```
./mvnw spring-boot:run
```

open http://localhost:8080 in a couple tabs and chat between them

## stack

- spring boot 3.2
- spring websocket
- stomp + sockjs
- lombok

## structure

```
src/main/java/io/renzo/chat/

```

messages go through `/app/send` and broadcast to `/topic/room`
