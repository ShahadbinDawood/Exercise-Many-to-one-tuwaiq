package com.example.exerciseonetoone.Service;

import com.example.exerciseonetoone.Api.ApiException;
import com.example.exerciseonetoone.DTO.IN.AddressDTOIn;
import com.example.exerciseonetoone.DTO.Out.AddressDTOOut;
import com.example.exerciseonetoone.DTO.Out.TeacherDTOOut;
import com.example.exerciseonetoone.Model.Address;
import com.example.exerciseonetoone.Model.Teacher;
import com.example.exerciseonetoone.Repository.AddressRepository;
import com.example.exerciseonetoone.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressService {
    private  final AddressRepository addressRepository;
    private  final TeacherRepository teacherRepository;
    public List<AddressDTOOut> getAllTeacherAddress (){
        List<AddressDTOOut> addressDTOOuts = new ArrayList<>();
        for (Address a : addressRepository.findAll()){
            addressDTOOuts.add(convertToDTO(a));
        }
        return addressDTOOuts;
    }
    public  void addTeacherAddress(Integer teacherID, AddressDTOIn addressDTOIn){
        Teacher teacher= teacherRepository.findTeachersById(teacherID);
        if (teacher==null){
            throw new ApiException("teacher not found");
        }
        Address address= new Address();
        address.setArea(addressDTOIn.getArea());
        address.setStreet(addressDTOIn.getStreet() );
        address.setBuildingNumber( addressDTOIn.getBuildingNumber());
        address.setTeacher(teacher);
        addressRepository.save(address);
    }
    public  void updateTeacherAddress(Integer teacherID, AddressDTOIn addressDTOIn){
        Teacher teacher= teacherRepository.findTeachersById(teacherID);
        if (teacher==null){
            throw new ApiException("teacher not found");
        }
        if(teacher.getAddress()  ==null){
            throw new ApiException("Address not found");
        }
        teacher.getAddress().setArea(addressDTOIn.getArea());
        teacher.getAddress().setStreet(addressDTOIn.getStreet());
        teacher.getAddress().setBuildingNumber(addressDTOIn.getBuildingNumber());
        teacherRepository.save(teacher);
    }
    public  void deleteTeacherAddress(Integer teacherID){
        Teacher teacher= teacherRepository.findTeachersById(teacherID);
        if (teacher==null){
            throw new ApiException("teacher not found");
        }
        Address address = teacher.getAddress();
        if (address==null){
            throw new ApiException("address not found");
        }
        teacher.setAddress(null);
        teacherRepository.save(teacher);
        addressRepository.delete(address);
    }
    public AddressDTOOut convertToDTO(Address address ){

        return new AddressDTOOut(address.getId() , address.getArea(), address.getStreet(), address.getBuildingNumber() );
    }

}
