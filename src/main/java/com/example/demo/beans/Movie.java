package com.example.demo.beans;


public class Movie {
	private String movieName;
    private String movieGenere;
	public String getMovieName() {
		return movieName;
	}
	public void setMovieName(String movieName) {
		this.movieName = movieName;
	}
	public String getMovieGenere() {
		return movieGenere;
	}
	public void setMovieGenere(String movieGenere) {
		this.movieGenere = movieGenere;
	}
	public Movie(String movieName, String movieGenere) {
		super();
		this.movieName = movieName;
		this.movieGenere = movieGenere;
	}
	@Override
	public String toString() {
		return "Movie [movieName=" + movieName + ", movieGenere=" + movieGenere + "]";
	}
	public Movie() {
		
	}
    
}
