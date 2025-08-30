package LLD.Head_First_Design_Patterns.Chapter_9.IteratorPattern.FacebookIterator;

public interface SocialNetwork {
    ProfileIterator createFriendsIterator(String profileEmail);
    ProfileIterator createCoworkersIterator(String profileEmail);
}
