package br.com.infnet;/*
The MIT License (MIT)

Copyright (c) 2016 Wolfgang Almeida <wolfgang.almeida@yahoo.com>

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
*/

import br.com.infnet.io.ConsoleIO;
import br.com.infnet.io.IO;
import br.com.infnet.model.Pessoa;
import br.com.infnet.util.ClassificarIMC;

class CalculoIMC {
	public static void programaIMC(IO io) {
		io.escrever("Insira seu peso: ");
		final double peso = Double.parseDouble(io.lerLinha());
		
		io.escrever("Insira sua altura: ");
		final double altura = Double.parseDouble(io.lerLinha());
		
		final Pessoa pessoa = new Pessoa(peso, altura);
		final double imc = pessoa.getImc();
		
		io.escrever(String.format("Seu índice de massa corporal é: %.2f kg/m²", imc));
		io.escrever(String.format("Classificação: %s.", ClassificarIMC.classificar(imc)));
	}
	
	public static void main(String[] args) {
		programaIMC(new ConsoleIO());
	}
}