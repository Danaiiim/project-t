package com.example.demo.dto;

import com.example.demo.entity.DealStage;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UpdateStageRequest {
    DealStage stage;
    Long changedByUserId;
    String lossReason;
}