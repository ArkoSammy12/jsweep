<p align="center">
  <img src="assets/screenshot.png" alt="jemu logo" width="200"/>
</p>

# jsweep

Simple Minesweeper game written in Java using Java Swing

## Building

*jsweep* is written in Java 25, so a Java Development Kit (JDK) targeting Java 25 or later to build this project.

Maven is used as the build and dependency management solution, though a wrapper is provided to avoid a local installation.
To build the project, clone or download the repository and run the following from the top-level directory:

### Windows

```
.\mvnw clean package
```

### macOS/Linux

```
./mvnw clean package
```

An output `.jar` should have then been generated in `/target/jsweep-x.y.z.jar`.

## License
This project is licensed under the [MIT License](LICENSE).