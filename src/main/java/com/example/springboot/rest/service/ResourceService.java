package com.example.springboot.rest.service;

import com.example.springboot.rest.model.dto.StateDto;

import java.util.List;

public interface ResourceService {
    List<StateDto> getStates();
    StateDto getState(int stateId);
}
