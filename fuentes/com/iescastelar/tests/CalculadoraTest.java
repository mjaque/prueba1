/*
 * Copyright (c) 2026 IES Castelar
 *
 * Este programa es software libre: puedes redistribuirlo y/o modificarlo
 * bajo los términos de la Licencia Pública General de GNU publicada por
 * la Free Software Foundation, ya sea la versión 3 de la Licencia, o
 * (a tu elección) cualquier versión posterior.
 *
 * Este programa se distribuye con la esperanza de que sea útil, pero
 * SIN NINGUNA GARANTÍA; incluso sin la garantía implícita de
 * COMERCIABILIDAD o IDONEIDAD PARA UN PROPÓSITO PARTICULAR. Consulta la
 * Licencia Pública General de GNU para más detalles.
 *
 * Deberías haber recibido una copia de la Licencia Pública General de
 * GNU junto con este programa. Si no es así, consulta
 * <https://www.gnu.org/licenses/>.
 */

package com.iescastelar.tests;

import com.iescastelar.Calculadora;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraTest{

	final Calculadora calculadora = new Calculadora();

	@Test
	void sumarDosNumerosPositivos(){
		assertEquals(5, calculadora.sumar(2, 3));
	}

	@Test
	void restarDosNumeros(){
		assertEquals(1, calculadora.restar(3, 2));
	}

	@Test
	void esPar(){
		assertTrue(calculadora.esPar(4));
		assertFalse(calculadora.esPar(5));
	}
}
