# Traffic Light Controller API

A simple, elegant API to control traffic light systems at intersections.

## Design Philosophy

This implementation follows the "simple, elegant code that reads like a narrative" principle:

- **Domain-Driven Design**: Core business logic in `IntersectionController` and `TrafficLight` entities
- **Immutability**: Using Java records for DTOs (`LightTransition`, `IntersectionState`)
- **Thread-Safety**: ReadWriteLock ensures concurrent access safety
- **Test-Driven**: Tests written first to drive the implementation

## Architecture

```
TrafficLight (Entity)
  ├─ Manages individual light state
  └─ Records transition history

IntersectionController (Aggregate Root)
  ├─ Coordinates multiple traffic lights
  ├─ Validates conflicting directions
  └─ Handles pause/resume operations

IntersectionRestController (API Layer)
  └─ Exposes REST endpoints
```

## Key Features

✅ State management for multiple directions (NORTH_SOUTH, EAST_WEST)  
✅ Conflict validation - prevents simultaneous green lights  
✅ Pause/resume operations  
✅ Complete timing history  
✅ Thread-safe for concurrent requests  
✅ Extensible for multiple intersections

## API Endpoints

### Get Current State
```
GET /api/intersection/state
```

### Change Light
```
POST /api/intersection/change
Body: {"direction": "NORTH_SOUTH", "color": "GREEN"}
```

### Pause Operation
```
POST /api/intersection/pause
```

### Resume Operation
```
POST /api/intersection/resume
```

### Get History
```
GET /api/intersection/history
```

## Running the Application

```bash
mvn spring-boot:run
```

The API will be available at `http://localhost:8080`

## Running Tests

```bash
mvn test
```

## Design Decisions

1. **Two-direction model**: Simplified to NORTH_SOUTH and EAST_WEST for clarity. Easily extensible to 4 directions.

2. **Synchronous API**: Current implementation is synchronous. For automatic light sequences, a scheduled service could be added.

3. **Single intersection**: Controller manages one intersection. For multiple intersections, use a repository pattern with intersection IDs.

4. **In-memory state**: No persistence layer in this kata. Production would use a database.

5. **Conflict rule**: Only GREEN lights conflict. YELLOW is allowed during transitions.

## Edge Cases Handled

- Conflicting green lights → `ConflictingDirectionException`
- Operations while paused → `OperationPausedException`
- Concurrent state changes → ReadWriteLock protection
- History ordering → Sorted by timestamp

## Future Enhancements

- Automatic light sequencing with configurable timings
- Multiple intersection support with unique IDs
- Persistence layer for state recovery
- WebSocket for real-time state updates
- More complex intersection types (4-way, roundabouts)
- Pedestrian crossing integration

## Time Allocation

- Domain model & tests: 40%
- Core business logic: 30%
- REST API: 20%
- Documentation: 10%
