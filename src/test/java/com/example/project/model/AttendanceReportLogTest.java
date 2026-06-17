package com.example.project.model;

import com.example.project.model.AttendanceReportLog;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AttendanceReportLogTest {

    @Mock
    private AttendanceReportLog attendanceReportLog;

    @InjectMocks
    private AttendanceReportLog attendanceReportLogInstance;

    @BeforeEach
    void setup() {
        attendanceReportLogInstance = new AttendanceReportLog();
    }

    @Test
    void testGetId() {
        // Arrange
        Long expectedId = 1L;

        // Act
        attendanceReportLogInstance.setId(expectedId);

        // Assert
        assertThat(attendanceReportLogInstance.getId()).isEqualTo(expectedId);
    }

    @Test
    void testGetIdNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> attendanceReportLogInstance.getId());
    }

    @Test
    void testGetReportDate() {
        // Arrange
        LocalDate expectedReportDate = LocalDate.of(2022, 1, 1);

        // Act
        attendanceReportLogInstance.setReportDate(expectedReportDate);

        // Assert
        assertThat(attendanceReportLogInstance.getReportDate()).isEqualTo(expectedReportDate);
    }

    @Test
    void testGetReportDateNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> attendanceReportLogInstance.getReportDate());
    }

    @Test
    void testGetType() {
        // Arrange
        String expectedType = "Daily";

        // Act
        attendanceReportLogInstance.setType(expectedType);

        // Assert
        assertThat(attendanceReportLogInstance.getType()).isEqualTo(expectedType);
    }

    @Test
    void testGetTypeNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> attendanceReportLogInstance.getType());
    }

    @Test
    void testGetSummary() {
        // Arrange
        String expectedSummary = "18 employees, 2 weekend workers";

        // Act
        attendanceReportLogInstance.setSummary(expectedSummary);

        // Assert
        assertThat(attendanceReportLogInstance.getSummary()).isEqualTo(expectedSummary);
    }

    @Test
    void testGetSummaryNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> attendanceReportLogInstance.getSummary());
    }

    @Test
    void testGetStatus() {
        // Arrange
        String expectedStatus = "Success";

        // Act
        attendanceReportLogInstance.setStatus(expectedStatus);

        // Assert
        assertThat(attendanceReportLogInstance.getStatus()).isEqualTo(expectedStatus);
    }

    @Test
    void testGetStatusNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> attendanceReportLogInstance.getStatus());
    }
}