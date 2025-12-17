package com.leadSarv.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsLeadChannelSourceDto extends BaseAuditDto {
    private String channelSource;
}
