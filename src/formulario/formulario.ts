import { HttpClient } from '@angular/common/http';
import { Component, OnInit } from '@angular/core';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';

@Component({
  selector: 'app-formulario',
  imports: [ReactiveFormsModule],
  templateUrl: './formulario.html',
  styleUrl: './formulario.css',
})
export class Formulario {
  ngOnInit(){
    
  }
  veiculoForm: FormGroup;
  constructor(private http: HttpClient, private fb: FormBuilder) {
    this.veiculoForm = this.fb.group({
          placa: ['', Validators.required],
          modelo: ['', Validators.required],
          anoFabricacao: [0, Validators.required],
        });
      }

    onSubmit() {
      console.log('Sucesso! ', this.veiculoForm);
      this.http.post('http://localhost:8080/api', this.veiculoForm)
    }
}
