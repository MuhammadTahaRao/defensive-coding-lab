package edu.lab.capstone;

import java.util.List;

public record ImportResult(
    int total,
    List<Enrollment> imported,
    List<InvalidRecordException> rejected
) {
}