package ru.practicum.shareit.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.practicum.shareit.booking.BookingStatus;
import ru.practicum.shareit.booking.model.Booking;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    // ДЛЯ АРЕНДАТОРА
    // All - все
    List<Booking> findAllByBookerIdOrderByStartDesc(Long bookerId);

    // Current - текущие
    List<Booking> findAllByBookerIdAndStartBeforeAndEndAfterOrderByStartDesc(
            Long bookerId,
            LocalDateTime now1,
            LocalDateTime now2);

    // Past - завершенные
    List<Booking> findAllByBookerIdAndEndBeforeOrderByStartDesc(Long bookerId, LocalDateTime now);

    // Future - будущие
    List<Booking> findAllByBookerIdAndStartAfterOrderByStartDesc(Long bookerId, LocalDateTime now);

    // Waiting, Rejected - ожидающие подтверждения, отклоненные
    List<Booking> findAllByBookerIdAndStatusOrderByStartDesc(Long bookerId, BookingStatus status);

    // ДЛЯ ВЛАДЕЛЬЦА
    // All - все
    List<Booking> findAllByItemOwnerIdOrderByStartDesc(Long ownerId);

    // Current - текущие
    List<Booking> findAllByItemOwnerIdAndStartBeforeAndEndAfterOrderByStartDesc(
            Long ownerId,
            LocalDateTime now1,
            LocalDateTime now2);

    // Past - завершенные
    List<Booking> findAllByItemOwnerIdAndEndBeforeOrderByStartDesc(Long ownerId, LocalDateTime now);

    // Future - будущие
    List<Booking> findAllByItemOwnerIdAndStartAfterOrderByStartDesc(Long ownerId, LocalDateTime now);

    // Waiting, Rejected - ожидающие подтверждения, отклоненные
    List<Booking> findAllByItemOwnerIdAndStatusOrderByStartDesc(Long ownerId, BookingStatus status);

    // Для lastBooking и nextBooking конкретной вещи
    Optional<Booking> findFirstByItemIdAndStatusAndStartLessThanEqualOrderByStartDesc(
            Long itemId, BookingStatus status, LocalDateTime now);

    Optional<Booking> findFirstByItemIdAndStatusAndStartAfterOrderByStartAsc(
            Long itemId, BookingStatus status, LocalDateTime now);

    // Все подтверждённые бронирования для списка вещей
    List<Booking> findAllByItemIdInAndStatusOrderByStartAsc(List<Long> itemIds, BookingStatus status);

    // Проверка завершённой аренды для возможности оставить отзыв (Comment)
    boolean existsByItemIdAndBookerIdAndStatusAndEndBefore(
            Long itemId, Long bookerId, BookingStatus status, LocalDateTime now);
}
