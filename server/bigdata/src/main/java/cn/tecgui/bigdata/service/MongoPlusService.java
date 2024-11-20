package cn.tecgui.bigdata.service;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface MongoPlusService {
    boolean save(Object data);
}
