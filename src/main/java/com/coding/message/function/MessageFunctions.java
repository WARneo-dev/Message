package com.coding.message.function;

import com.coding.message.dto.AccountsMsgDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Function;

@Configuration
public class MessageFunctions {

    private static final Logger logger = LoggerFactory.getLogger(MessageFunctions.class);

    /**
     * Bean function that processes an AccountsMsgDto object by logging the email sending action.
     *
     * @return a function that takes an AccountsMsgDto as input, logs the email sending action,
     * and returns the same AccountsMsgDto object.
     */
    @Bean
    public Function<AccountsMsgDto, AccountsMsgDto> email() {
         return accountsMsgDto -> {
             logger.info("Sending email with details {}", accountsMsgDto.toString());
             return accountsMsgDto;
         };
    }

    /**
     * Bean function that processes an AccountsMsgDto object by logging the sms sending action.
     *
     * @return a function that takes an AccountsMsgDto as input, logs the sms sending action,
     * and returns the account number from the AccountsMsgDto object.
     */
    @Bean
    public Function<AccountsMsgDto, Long> sms() {
        return accountsMsgDto -> {
            logger.info("Sending sms with details {}", accountsMsgDto.toString());
            return accountsMsgDto.accountNo();
        };
    }
}
