import { Dijagnoza } from "./dijagnoza";
import { Odeljenje } from "./odeljenje";
//DATA TRANSFER OBJEKTI-KLASE-NJIHOV JEDINI ZADATAK JE MAPIRANJE IZ JSONA U NASPRIKAZNG
export class Pacijent{
    id!:number;
    ime!:string;
    prezime!:string;
    zdrOsiguranje!:boolean;
    datumRodjenja!:Date;
    odeljenje!:Odeljenje;
    dijagnoza!:Dijagnoza;
}