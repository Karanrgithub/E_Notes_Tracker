package com.karan.service;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.karan.entity.Notes;
import com.karan.entity.User;
import com.karan.repository.NotesRepository;


@Service
public class NotesServiceImpl implements NotesService{

	@Autowired
	private NotesRepository notesRepo;
	
	@Override
	public Notes saveNotes(Notes notes) {
		Notes save = notesRepo.save(notes);
		return save;
	}

	@Override
	public Notes getNotesById(int id) {
		return notesRepo.findById(id).get();
	}

	@Override
	public List<Notes> getNotesByUser(User user) {
		
		return notesRepo.findByUser(user);
	}

	@Override
	public Notes updateNotes(Notes notes) {
		
		return notesRepo.save(notes);
	}

	@Override
	public boolean deleteNotes(int id) {
		Notes notes = notesRepo.findById(id).get();
		
		if(notes!=null) {
			notesRepo.delete(notes);
			return true;
		}
		return false;
	}

}
