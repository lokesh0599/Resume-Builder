package com.resumebuilder.demoresumebuilder.Service;

import com.resumebuilder.demoresumebuilder.Dto.UserDto;
import com.resumebuilder.demoresumebuilder.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class UserServiceimp implements UserService{
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
@Override
   public UserDto getUserById(Long id){
        return (UserDto) userRepository.findById(id).stream()
                .map(user -> modelMapper.map(user, UserDto.class));
    }

    public Stream<UserDto> getAllUser(){
    return userRepository.findAll().stream().map(user -> modelMapper.map(user, UserDto.class));
    }
}
