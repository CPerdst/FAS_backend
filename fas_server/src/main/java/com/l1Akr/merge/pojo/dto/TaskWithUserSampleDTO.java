package com.l1Akr.merge.pojo.dto;

import com.l1Akr.merge.pojo.po.SampleBasePO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaskWithUserSampleDTO {

    SampleBasePO sampleBasePO;

    Integer userId;

}
