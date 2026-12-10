package com.example.sources;

import com.example.qualite_devpt_javafx.tp6.compteur_mvc_exemple.Sujet;

/**
 * Interface pour les differents observateurs de Sujet
 *
 */
public interface Observateur {
	public void actualiser(Sujet s);
}
