package com.example.springboot.rest.service;

import com.example.springboot.rest.model.dto.StateDto;
import com.example.springboot.rest.model.dto.SuburbDto;
import com.example.springboot.rest.model.entity.State;
import com.example.springboot.rest.repository.StateRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ResourceServiceImpl implements ResourceService{
    @Autowired
    private StateRepository stateRepository;

    @Override
    public List<StateDto> getStates() {
        return stateRepository.findAllDto();
    }

    @Override
    public StateDto getState(int stateId) {
        Optional<State> stateOpt = stateRepository.findStateById(stateId);
        State state = stateOpt.orElseThrow(() -> new EntityNotFoundException("State not found"));
        //convert to DTO
        StateDto.StateDtoBuilder stateDtoBuilder = StateDto.builder()
                .id(state.getId())
                .name(state.getName())
                .suburbs(state.getSuburbs().stream().map(suburb -> new SuburbDto(suburb.getId(), suburb.getName())).toList());
        return stateDtoBuilder.build();
    }

}
