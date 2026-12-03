
package com.hostel.service;

import com.hostel.dto.SummaryResponse;
import com.hostel.exception.ResourceNotFoundException;
import com.hostel.model.HostelStudent;
import com.hostel.repository.HostelRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class HostelServiceImpl implements HostelService {

    private final HostelRepository repository;

    public HostelServiceImpl(HostelRepository repository) {
        this.repository = repository;
    }

    private void checkFees(HostelStudent s) {
        if (s.getFeesPaid().compareTo(s.getTotalFees()) > 0) {
            throw new IllegalArgumentException(
                "Fees paid cannot be greater than total fees"
            );
        }
    }

    // ADD STUDENT
    @Override
    public HostelStudent addStudent(HostelStudent student) {

        checkFees(student);

        String name = student.getStudentName().trim();

        // Prevent duplicate student names
        if (repository.existsByStudentNameIgnoreCase(name)) {
            throw new IllegalArgumentException(
                "Student name '" + name + "' already exists!"
            );
        }

        student.setStudentName(name);
        student.setId(null);

        student.calculatePending();

        return repository.save(student);
    }

    // GET ALL STUDENTS
    @Override
    @Transactional(readOnly = true)
    public List<HostelStudent> getAllStudents() {
        return repository.findAll();
    }

    // GET STUDENT BY ID
    @Override
    @Transactional(readOnly = true)
    public HostelStudent getStudentById(Long id) {
        return repository.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException(
                    "Student not found with id " + id
                )
            );
    }

    // UPDATE STUDENT
    @Override
    public HostelStudent updateStudent(Long id, HostelStudent updated) {

        checkFees(updated);

        HostelStudent existing = getStudentById(id);

        String name = updated.getStudentName().trim();

        // Prevent duplicate name during update
        // Exclude the student currently being edited
        if (repository.existsByStudentNameIgnoreCaseAndIdNot(name, id)) {
            throw new IllegalArgumentException(
                "Student name '" + name + "' already exists!"
            );
        }

        existing.setStudentName(name);
        existing.setRoomNumber(updated.getRoomNumber());
        existing.setAdmissionDate(updated.getAdmissionDate());
        existing.setTotalFees(updated.getTotalFees());
        existing.setFeesPaid(updated.getFeesPaid());

        existing.calculatePending();

        return repository.save(existing);
    }

    // DELETE STUDENT
    @Override
    public void deleteStudent(Long id) {
        repository.delete(getStudentById(id));
    }

    // SEARCH BY NAME
    @Override
    @Transactional(readOnly = true)
    public List<HostelStudent> searchByName(String name) {
        return repository.findByStudentNameContainingIgnoreCase(name);
    }

    // GET STUDENTS BY ROOM
    @Override
    @Transactional(readOnly = true)
    public List<HostelStudent> getByRoom(String roomNumber) {
        return repository.findByRoomNumberIgnoreCase(roomNumber);
    }

    // DASHBOARD SUMMARY
    @Override
    @Transactional(readOnly = true)
    public SummaryResponse getSummary() {

        return new SummaryResponse(
            repository.count(),
            repository.sumTotalFees(),
            repository.sumFeesPaid(),
            repository.sumPendingFees()
        );
    }
}
