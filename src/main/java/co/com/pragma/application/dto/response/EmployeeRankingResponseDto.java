package co.com.pragma.application.dto.response;

public class EmployeeRankingResponseDto {
    private Long employeeId;
    private Double averageDurationInMinutes;

    public EmployeeRankingResponseDto() {
    }

    public EmployeeRankingResponseDto(Long employeeId, Double averageDurationInMinutes) {
        this.employeeId = employeeId;
        this.averageDurationInMinutes = averageDurationInMinutes;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public Double getAverageDurationInMinutes() {
        return averageDurationInMinutes;
    }

    public void setAverageDurationInMinutes(Double averageDurationInMinutes) {
        this.averageDurationInMinutes = averageDurationInMinutes;
    }
}
