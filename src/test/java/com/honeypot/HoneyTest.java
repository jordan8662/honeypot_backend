package com.honeypot;


import com.honeypot.service.IHoneyPotReleaseService;
import com.honeypot.service.IHoneyPotTransferService;
import com.honeypot.service.IHoneyPotUserService;
import com.honeypot.vo.UserHoneyInfoVO;
import com.honeypot.vo.UserInviteesVO;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.math.BigDecimal;

@SpringBootTest(classes = HoneyPotNftApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@RunWith(SpringRunner.class)
@Slf4j
public class HoneyTest {


    @Autowired
    private IHoneyPotReleaseService honeyPotReleaseService;
    @Autowired
    private IHoneyPotUserService honeyPotUserService;
    @Autowired
    private IHoneyPotTransferService honeyPotTransferService;
    @Test
    public void test7() {
        honeyPotTransferService.transfer("0xdb0f26feeed152d16145dcfcee9bfa4e918434e2","0x1b69845199536D7487C245d9E8c0b9134f91ab79",new BigDecimal("100"));
    }

}
