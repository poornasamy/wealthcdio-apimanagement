# Traffic Light API Examples

## Get Current State
```bash
curl http://localhost:8080/api/intersection/state
```

## Change Light to Green (North-South)
```bash
curl -X POST http://localhost:8080/api/intersection/change \
  -H "Content-Type: application/json" \
  -d '{"direction":"NORTH_SOUTH","color":"GREEN"}'
```

## Change Light to Yellow (North-South)
```bash
curl -X POST http://localhost:8080/api/intersection/change \
  -H "Content-Type: application/json" \
  -d '{"direction":"NORTH_SOUTH","color":"YELLOW"}'
```

## Change Light to Red (North-South)
```bash
curl -X POST http://localhost:8080/api/intersection/change \
  -H "Content-Type: application/json" \
  -d '{"direction":"NORTH_SOUTH","color":"RED"}'
```

## Change Light to Green (East-West)
```bash
curl -X POST http://localhost:8080/api/intersection/change \
  -H "Content-Type: application/json" \
  -d '{"direction":"EAST_WEST","color":"GREEN"}'
```

## Pause Operations
```bash
curl -X POST http://localhost:8080/api/intersection/pause
```

## Resume Operations
```bash
curl -X POST http://localhost:8080/api/intersection/resume
```

## Get History
```bash
curl http://localhost:8080/api/intersection/history
```

## Test Conflict (should fail)
```bash
# First set North-South to GREEN
curl -X POST http://localhost:8080/api/intersection/change \
  -H "Content-Type: application/json" \
  -d '{"direction":"NORTH_SOUTH","color":"GREEN"}'

# Then try to set East-West to GREEN (will fail)
curl -X POST http://localhost:8080/api/intersection/change \
  -H "Content-Type: application/json" \
  -d '{"direction":"EAST_WEST","color":"GREEN"}'
```
