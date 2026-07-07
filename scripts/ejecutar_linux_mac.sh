#!/usr/bin/env bash
mvn clean package
java -cp target/classes pe.utp.micromouse.app.MicroMouseApp
