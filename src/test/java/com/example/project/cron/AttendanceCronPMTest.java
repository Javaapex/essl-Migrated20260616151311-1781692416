package com.example.project.cron;

import com.example.project.controller.AttendanceController;
import com.example.project.service.WeeklyAttendanceReportService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AttendanceCronPMTest {

    @Mock
    private WeeklyAttendanceReportService weeklyReportService;

    @Mock
    private AttendanceController attendanceController;

    @InjectMocks
    private AttendanceCronPM attendanceCronPM;

    @BeforeEach
    public void setup() {
        attendanceCronPM = new AttendanceCronPM(weeklyReportService, attendanceController);
    }

    @Test
    public void testSendDailyEmail() {
        // Arrange
        when(attendanceController.sendAttendanceEmailHtml(anyString(), anyString(), anyString(), anyString())).thenReturn("Email sent");

        // Act
        attendanceCronPM.sendDailyEmail();

        // Assert
        verify(attendanceController, times(1)).sendAttendanceEmailHtml(anyString(), anyString(), anyString(), anyString());
        verifyNoMoreInteractions(attendanceController);
    }

    @Test
    public void testSendDailyEmail_ThrowsException() {
        // Arrange
        when(attendanceController.sendAttendanceEmailHtml(anyString(), anyString(), anyString(), anyString())).thenThrow(new RuntimeException("Test exception"));

        // Act and Assert
        assertThrows(RuntimeException.class, () -> attendanceCronPM.sendDailyEmail());
    }

    @Test
    public void testSendWeeklyEmail() {
        // Arrange
        LocalDate today = LocalDate.now();
        LocalDate currentMonday = LocalDate.of(2022, 1, 3); // Monday
        when(weeklyReportService.getWeekStartMonday(today)).thenReturn(currentMonday);
        when(attendanceController.sendWeeklyAttendanceEmailHtml(anyString(), anyString())).thenReturn("Weekly email sent");

        // Act
        attendanceCronPM.sendWeeklyEmail();

        // Assert
        verify(weeklyReportService, times(1)).getWeekStartMonday(today);
        verify(attendanceController, times(1)).sendWeeklyAttendanceEmailHtml(currentMonday.toString(), "Cron");
        verifyNoMoreInteractions(attendanceController);
    }

    @Test
    public void testSendWeeklyEmail_ThrowsException() {
        // Arrange
        LocalDate today = LocalDate.now();
        LocalDate currentMonday = LocalDate.of(2022, 1, 3); // Monday
        when(weeklyReportService.getWeekStartMonday(today)).thenReturn(currentMonday);
        when(attendanceController.sendWeeklyAttendanceEmailHtml(anyString(), anyString())).thenThrow(new RuntimeException("Test exception"));

        // Act and Assert
        assertThrows(RuntimeException.class, () -> attendanceCronPM.sendWeeklyEmail());
    }

    @Test
    public void testSendWeeklyEmail_InvalidDate() {
        // Arrange
        LocalDate today = LocalDate.now();
        when(weeklyReportService.getWeekStartMonday(today)).thenReturn(null);

        // Act and Assert
        assertThrows(NullPointerException.class, () -> attendanceCronPM.sendWeeklyEmail());
    }
}