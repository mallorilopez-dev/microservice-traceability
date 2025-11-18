package co.com.pragma.application.dto.response;

public class OrderEfficiencyResponseDto {
    private Long orderId;
    private Long durationInMinutes;

    public OrderEfficiencyResponseDto() {
    }

    public OrderEfficiencyResponseDto(Long orderId, Long durationInMinutes) {
        this.orderId = orderId;
        this.durationInMinutes = durationInMinutes;
    }

    public Long getDurationInMinutes() {
        return durationInMinutes;
    }

    public void setDurationInMinutes(Long durationInMinutes) {
        this.durationInMinutes = durationInMinutes;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }
}
