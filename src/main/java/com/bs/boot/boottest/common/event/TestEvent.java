package com.bs.boot.boottest.common.event;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationEvent;

public class TestEvent extends ApplicationEvent {
    private Object source;
    public TestEvent(Object source) {
        super(source);
    }

}
