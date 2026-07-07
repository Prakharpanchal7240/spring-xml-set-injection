package spring.injecting_set;

import java.util.Set;

public class Course {

	Set<String> set;

	public Set<String> getSet() {
		return set;
	}

	public void setSet(Set<String> set) {
		this.set = set;
	}

	@Override
	public String toString() {
		return "Course [set=" + set + "]";
	}
	
	
}
