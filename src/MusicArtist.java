public class MusicArtist {
//varbl;sdffd
private int age;
private String name;
private boolean isActive;
private double avgSongLength;
private Album album;

//counter?
private static int count = 0;

//constructors 
public MusicArtist() {
age = 50;
name = "John Music";
isActive = true;
avgSongLength = 180;
album = album;
count++;
}


public MusicArtist(int age, String name, boolean isActive, double avgSongLength, Album album) {
this.age = age;
this.name = name;
this.isActive = isActive;
this.avgSongLength = avgSongLength;
this.album = album;
count++;
}



//add third constructor here
public MusicArtist(String nonMusician, int age) {
this.age = age;
this.name = nonMusician;
isActive = false;
avgSongLength = 0;
}





//tostring
public String toString() {
return "age: " + age + " name: " + name + " is active: " + isActive + " album name: " + album;
}




//getters
public int getAge() {
return age;
}
public String getName() {
return name;
}
public boolean getIsActive() {
return isActive;
}
public double getAvgSongLength() {
return avgSongLength;
}


//setters
public void setAge(int age) {
this.age = age;
}
public void setName(String name) {
this.name = name;
}
public void setIsActive(boolean isActive) {
this.isActive = isActive;
}
public void setAvgSongLength(double avgSongLength) {
this.avgSongLength = avgSongLength;
}
public void getCount() {
return count;
}


}