package com.karan.controller;

import java.security.Principal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.karan.entity.Notes;
import com.karan.entity.User;
import com.karan.repository.NotesRepository;
import com.karan.repository.UserRepository;
import com.karan.service.NotesService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/user")
public class UserController {

    private final NotesRepository notesRepository;

	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private NotesService notesService;

    UserController(NotesRepository notesRepository) {
        this.notesRepository = notesRepository;
    }
	
	@ModelAttribute
	public User getUser(Principal p, Model model) {
		String email = p.getName();
		User user = userRepo.findByEmail(email);
		model.addAttribute("user", user);
		return user;
	}
	
	@GetMapping("/addnotes")
	public String addNotes() {
		return "add_notes";
	}
	@GetMapping("/editnotes/{id}")
	public String editNotes(@PathVariable int id, Model model) {
		
		Notes notes = notesService.getNotesById(id);
		model.addAttribute("notes", notes);
		return "edit_notes";
	}
	@GetMapping("/viewnotes")
	public String viewNotes(Principal p , Model model) {
		User userlist = getUser(p, model);
		List<Notes> userNotes = notesService.getNotesByUser(userlist);
		model.addAttribute("userNotes", userNotes);
		return "view_notes";
	}
	
	
	@PostMapping("/saveNotes")
	public String saveNotes(@ModelAttribute Notes notes, Model model, HttpSession session, Principal p) {
		
		notes.setDate(LocalDate.now());
		notes.setUser(getUser(p, model));
		
		Notes saveNotes = notesService.saveNotes(notes);
		if(saveNotes!=null) {
			session.setAttribute("msg", "Notes Added Successfully");
		}
		else {
			session.setAttribute("msg", "Notes Not Added Due To Some Error");
			
		}
		
		return "redirect:/user/addnotes";
	}
	
	
	@PostMapping("/updatenotes")
	public String updateNotes(@ModelAttribute Notes notes, Principal p, Model model, HttpSession session) {
		
		notes.setDate(LocalDate.now());
		notes.setUser(getUser(p, model));
		
		Notes saveNotes = notesService.updateNotes(notes);
		
		if(saveNotes != null) {
			session.setAttribute("msg", "Notes Update Successfully");
		} else {
			session.setAttribute("msg", "some Error is Occure");
		}
		
		return "redirect:/user/viewnotes";
	}
	
	@GetMapping("/deletenotes/{id}")
	public String deleteNotes(@PathVariable int id, HttpSession session) {
		boolean deleteNotes = notesService.deleteNotes(id);
		if(deleteNotes) {
			session.setAttribute("msg", "Notes Deleted Successfully");
		}
		else {
			session.setAttribute("msg", "some Error is Occure");
		}
		
		
		return "redirect:/user/viewnotes";
	}
}
