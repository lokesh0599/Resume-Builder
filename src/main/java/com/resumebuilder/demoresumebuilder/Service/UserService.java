package com.resumebuilder.demoresumebuilder.Service;

import com.resumebuilder.demoresumebuilder.Dto.UserDto;

import java.util.stream.Stream;

public interface UserService {
    UserDto getUserById(Long id);

    Stream<UserDto> getAllUser();
}
