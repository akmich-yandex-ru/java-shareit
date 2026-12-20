package ru.practicum.shareit.item.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import ru.practicum.shareit.comment.dto.CommentDto;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ItemDto {
    public interface Create{}

    public interface Update{}

    private Long id;

    @NotBlank(groups = Create.class, message = "Название вещи не должно быть пустым")
    private String name;

    @NotBlank(groups = Create.class, message = "Описание вещи не должно быть пустым")
    private String description;

    @NotNull(groups = Create.class, message = "Статус вещи не должно быть пустым")
    private Boolean available;

    private Long requestId;

    private BookingShortDto lastBooking;

    private BookingShortDto nextBooking;

    private List<CommentDto> comments;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BookingShortDto {
        private Long id;
        private Long bookerId;
        private LocalDateTime start;
        private LocalDateTime end;
    }
}
