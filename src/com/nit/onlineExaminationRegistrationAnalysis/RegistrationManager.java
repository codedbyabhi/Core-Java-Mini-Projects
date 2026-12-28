package com.nit.onlineExaminationRegistrationAnalysis;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Vector;

public class RegistrationManager {
	public Vector<Integer> registrationAttempt = new Vector<Integer>();
	public HashSet<Integer> uniqueRegistrations = new HashSet<Integer>();

	public void addRegisdtration(int registrationId) {

		registrationAttempt.add(registrationId);
		uniqueRegistrations.add(registrationId);
	}

	public int countDuplicateAttemps() {

		return registrationAttempt.size() - uniqueRegistrations.size();
	}

	public int getUniqueRegistrationCount() {

		return uniqueRegistrations.size();
	}

	public void displayUniqueRegistration() {

		for (Integer id : uniqueRegistrations) {

			System.out.println(id);
		}
	}

	public int getMaximumFrequency() {

		int maxCount = 0;
		for (int i = 0; i <= registrationAttempt.size() - 1; i++) {

			int count = 0;
			for (int j = 0; j <= registrationAttempt.size() - 1; j++) {
				if (registrationAttempt.get(i) == registrationAttempt.get(j)) {
					count++;
				}
			}
			if (count > maxCount) {
				maxCount = count;

			}
		}
		return maxCount;

	}

	public void displayMostFrequentRegidstrations() {

		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();

		for (int i = 0; i <= registrationAttempt.size() - 1; i++) {

			map.put(registrationAttempt.get(i), map.getOrDefault(registrationAttempt.get(i), 0) + 1);
		}
		int maxFrequency = getMaximumFrequency();

		for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

			if (entry.getValue() == maxFrequency) {
				
				System.out.println(entry);
			}
		}

	}
	public boolean searchRegistration(int id) {
		
		return uniqueRegistrations.contains(id);
	}

}
