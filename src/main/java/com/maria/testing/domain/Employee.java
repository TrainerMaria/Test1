package com.maria.testing.domain;

/**
 * Simple domain model.
 * Using Java 21 record for clean code.
 */
public record Employee(Long id, String name, double salary) {}
