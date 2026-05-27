# FirstClubMembership

A starter Java membership management project using Maven.

## Project structure

```
FirstClubMembership/
 └── src/
     └── com/
         └── firstclub/
             └── membership/
                 ├── engine/
                 ├── model/
                 ├── repository/
                 ├── service/
                 └── util/
```

## Build and run

```bash
cd /home/mahesh/FirstClubMembership
mvn compile
mvn exec:java -Dexec.mainClass=com.firstclub.membership.engine.App
```

## Package overview

- `engine` - application entry point
- `model` - domain objects
- `repository` - persistence layer
- `service` - business logic
- `util` - helper utilities
