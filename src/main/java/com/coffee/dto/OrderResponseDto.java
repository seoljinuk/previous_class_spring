package com.coffee.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data // @Getter, @Setter, @ToString, @EqualsAndHashCode, @RequiredArgsConstructor를 자동으로 포함합니다.
@NoArgsConstructor // 매개 변수가 없는 기본 생성자를 자동 생성합니다.
@AllArgsConstructor // 모든 필드를 매개 변수로 받는 생성자를 자동 생성합니다.
public class OrderResponseDto {
    private Long orderId; // 주문의 고유 번호 (PK 기반)
    private LocalDate orderDate; // 주문 날짜 (LocalDate → 2025-10-01 같은 형식)

    private String status; // 주문 상태 (예: "READY", "SHIPPED", "CANCELLED")
    private List<OrderProduct> orderItems; // 주문에 속한 상품 목록 (아래 정의된 OrderProduct 객체 리스트)

    @Data
    @AllArgsConstructor 
    public static class OrderProduct { // OrderResponseDto 내부의 정적(static) 이너 클래스.
		// OrderProduct 은 주문 항목 하나를 표현.	
        private String productName;
        private int quantity;
    }
}
