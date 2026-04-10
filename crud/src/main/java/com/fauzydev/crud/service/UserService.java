package com.fauzydev.crud.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fauzydev.crud.dto.UserRequestDTO;
import com.fauzydev.crud.dto.UserResponseDTO;
import com.fauzydev.crud.entity.User;
import com.fauzydev.crud.exception.custom.UserAlreadyExistsException;
import com.fauzydev.crud.exception.custom.UserNotFoundException;
import com.fauzydev.crud.mapstruct.UserMapper;
import com.fauzydev.crud.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;
    private final UserMapper mapper;

    @Transactional
    public UserResponseDTO save(UserRequestDTO dto) {

        if (repository.existsByEmail(dto.getEmail())) {
            throw new UserAlreadyExistsException();
        }

        User user = mapper.toEntity(dto);
        return mapper.toResponseDTO(repository.save(user));
    }

    @Transactional(readOnly = true)
    public UserResponseDTO findByEmail(String email) {

        User user = buscarPorEmail(email);

        return mapper.toResponseDTO(user);
    }

    @Transactional(readOnly = true)
    public List<UserResponseDTO> findAll() {

        return mapper.toResponseDTOList(repository.findAll());
    }

    @Transactional(readOnly = true)
    public UserResponseDTO buscarPorId(Long id) {
       
        User user = repository.findById(id).orElseThrow(() -> new UserNotFoundException());
        return mapper.toResponseDTO(user);
    }

    @Transactional
    public UserResponseDTO update(String email, UserRequestDTO dto) {

        User userAntigo = buscarPorEmail(email);

        if (!userAntigo.getEmail().equals(dto.getEmail()) && repository.existsByEmail(dto.getEmail())) {
            throw new UserAlreadyExistsException();
        }

        mapper.updateEntityFromDto(dto, userAntigo);

        User atualizado = repository.save(userAntigo);

        return mapper.toResponseDTO(atualizado);
    }

    @Transactional
    public void deleteById(Long id) {

        User user = repository.findById(id).orElseThrow(() -> new UserNotFoundException());

        repository.delete(user);
    }

    private User buscarPorEmail(String email) {
        
        User user = repository.findByEmail(email).orElseThrow(() -> new UserNotFoundException());
        return user;
    }
    
}
