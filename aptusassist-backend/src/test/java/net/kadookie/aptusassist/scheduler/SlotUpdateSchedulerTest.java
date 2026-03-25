package net.kadookie.aptusassist.scheduler;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Collections;

import org.junit.jupiter.api.Test;

import net.kadookie.aptusassist.dto.LoginResponse;
import net.kadookie.aptusassist.service.LoginService;
import net.kadookie.aptusassist.service.NotificationService;
import net.kadookie.aptusassist.service.SlotDbService;
import net.kadookie.aptusassist.service.SlotService;

class SlotUpdateSchedulerTest {

    @Test
    void updateSlotsUsesConfiguredBookingGroupId() {
        LoginService loginService = mock(LoginService.class);
        SlotService slotService = mock(SlotService.class);
        SlotDbService dbService = mock(SlotDbService.class);
        NotificationService notificationService = mock(NotificationService.class);

        LoginResponse loginResponse = new LoginResponse();
        loginResponse.setSuccess(true);
        when(loginService.login("user", "password")).thenReturn(loginResponse);
        when(dbService.findAllSlots()).thenReturn(Collections.emptyList());
        doAnswer(invocation -> {
            LoginResponse response = invocation.getArgument(2);
            response.setSlots(Collections.emptyList());
            return null;
        }).when(slotService).fetchSlots(any(), any(), any());

        SlotUpdateScheduler scheduler = new SlotUpdateScheduler(
                loginService,
                slotService,
                dbService,
                notificationService,
                "user",
                "password",
                9,
                1);

        scheduler.updateSlots();

        verify(slotService).fetchSlots(any(), eq("9"), eq(loginResponse));
    }
}
