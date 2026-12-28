package com.mini.HospitalEmergencyPatientManagementSystem;

import java.util.Comparator;

public class PatientPriorityComparator implements Comparator<Patient> {

	public int compare(Patient o1, Patient o2) {

		if (o1.getPriority() != o2.getPriority()) {

			return o1.getPriority() - o2.getPriority();
		} 
		else if (o1.getAge() != o2.getAge()) {

			return o2.getAge() - o1.getAge();
		} 
		else {
			
			return o1.getId() - o2.getId();
		}
	}

}
