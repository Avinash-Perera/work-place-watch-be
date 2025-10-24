package com.rapid_code.inci.user;


import com.rapid_code.inci.user.request.ChangePasswordRequest;
import com.rapid_code.inci.user.request.ProfileUpdateRequest;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;

public interface UserService extends UserDetailsService {

    void updateProfileInfo(ProfileUpdateRequest request, String userId);

    void changePassword(ChangePasswordRequest request, String userId);

    void deactivateAccount(String userId);

    void reactivateAccount(String userId);

    void deleteAccount(String userId);

    List<UserListResponse> getAllUsers();
}
