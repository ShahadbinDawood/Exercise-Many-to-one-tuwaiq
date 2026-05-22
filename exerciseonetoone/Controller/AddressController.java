package com.example.exerciseonetoone.Controller;


import com.example.exerciseonetoone.Api.ApiResponse;
import com.example.exerciseonetoone.DTO.IN.AddressDTOIn;
import com.example.exerciseonetoone.Model.Address;
import com.example.exerciseonetoone.Model.Teacher;
import com.example.exerciseonetoone.Service.AddressService;
import com.example.exerciseonetoone.Service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/teacher-address")
@RequiredArgsConstructor
public class AddressController {
    private final AddressService addressService;
    @GetMapping("/all")
    public ResponseEntity<?> getAllTeacherAddress() {
        return ResponseEntity.status(200).body(addressService.getAllTeacherAddress());
    }

    @PostMapping("/add/{teacherId}")
    public ResponseEntity<?> addTeacherAddress( @PathVariable Integer teacherId,@RequestBody @Valid AddressDTOIn address ) {

        addressService.addTeacherAddress(teacherId,address);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher AddressDTOIn added successfully"));
    }
    @PutMapping("/update/{teacherId}")
    public ResponseEntity<?> updateTeacherAddress(@PathVariable Integer teacherId, @RequestBody @Valid AddressDTOIn address) {

        addressService.updateTeacherAddress(teacherId,address);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher AddressDTOIn updated successfully"));
    }

    @DeleteMapping("/delete/{teacherId}")
    public ResponseEntity<?> deleteTeacherAddress(@PathVariable Integer teacherId) {
       addressService.deleteTeacherAddress(teacherId);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher AddressDTOIn deleted successfully"));
    }
}
