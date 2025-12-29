package testngsessions;

import org.testng.annotations.Test;

public class CRUDTest {
	
	public int addUser() {
		return 123;
	}
	
	public String getUser(int uid) {
		return "user info for " + uid ;
	}

	public String updateUser(int uid) {
		return "updated user info for " + uid ;
	}

	public String deleteUser(int uid) {
		return "deleted user info for " + uid ;
	}
	
	
	@Test
	public void addUserTest() {
		addUser();
	}
	
	@Test
	public void getUserTest() {
		int uid = addUser();
		String userInfo = getUser(uid);
		System.out.println(userInfo);
	}

	@Test
	public void updateUserTest() {
		int uid = addUser();
		String UpdatedUserInfo = updateUser(uid);
		System.out.println(UpdatedUserInfo);
		String userInfo = getUser(uid);
		System.out.println(userInfo);
	}

	@Test
	public void deleteUserTest() {
	 int uid = addUser();
	 deleteUser(uid);
	 getUser(uid);
	 
	}


}
