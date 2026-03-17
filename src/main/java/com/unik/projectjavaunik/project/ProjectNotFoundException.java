package com.unik.projectjavaunik.project;

public class ProjectNotFoundException extends RuntimeException {

    public ProjectNotFoundException(Long id) {
        super("Проект с идентификатором " + id + " не найден");
    }
}
