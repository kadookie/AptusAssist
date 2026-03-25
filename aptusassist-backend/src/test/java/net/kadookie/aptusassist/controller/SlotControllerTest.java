package net.kadookie.aptusassist.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.Collections;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import net.kadookie.aptusassist.service.LoginService;
import net.kadookie.aptusassist.service.SlotDbService;
import net.kadookie.aptusassist.service.SlotService;

class SlotControllerTest {

    @Test
    void getSlotsDefaultsToCurrentWeekWhenPassDateIsMissing() {
        SlotDbService dbService = mock(SlotDbService.class);
        when(dbService.findAllSlots()).thenReturn(Collections.emptyList());

        SlotController controller = new SlotController(
                dbService,
                mock(SlotService.class),
                mock(LoginService.class),
                "user",
                "password",
                7);

        ResponseEntity<Map<String, Object>> response = controller.getSlots(null, false);

        String expectedMonday = LocalDate.now()
                .with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
                .toString();
        assertEquals(expectedMonday, response.getBody().get("passDate"));
    }

    @Test
    void getSlotsFallsBackToCurrentWeekWhenPassDateIsInvalid() {
        SlotDbService dbService = mock(SlotDbService.class);
        when(dbService.findAllSlots()).thenReturn(Collections.emptyList());

        SlotController controller = new SlotController(
                dbService,
                mock(SlotService.class),
                mock(LoginService.class),
                "user",
                "password",
                7);

        ResponseEntity<Map<String, Object>> response = controller.getSlots("not-a-date", false);

        String expectedMonday = LocalDate.now()
                .with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
                .toString();
        assertEquals(expectedMonday, response.getBody().get("passDate"));
    }
}
