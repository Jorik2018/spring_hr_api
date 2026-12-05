/*     */ package gob.regionancash.rh.escalafon.jpa;
/*     */ 
/*     */ import gob.regionancash.rh.jpa.Employee;
/*     */ import java.util.Date;
/*     */ import org.isobit.directory.jpa.Dependency;
/*     */ import org.isobit.util.XDate;
/*     */ 
/*     */ public class TiempoServicioDet
/*     */ {
/*  10 */   public static final int[] vv = new int[] { 0, 0, 0 };
/*     */   
/*  12 */   private short movimiento = 1;
/*     */   private String tipo;
/*     */   private Employee employee;
/*     */   private String descripcion;
/*     */   private String abrev;
/*     */   private Dependency dependency;
/*     */   private String document;
/*     */   private Date fechaIni;
/*     */   private Date fechaFin;
/*     */   private String periodo;
/*     */   
/*     */   public short getMovimiento() {
/*  24 */     return this.movimiento;
/*     */   }
/*     */   
/*     */   public void setMovimiento(short movimiento) {
/*  28 */     this.movimiento = movimiento;
/*     */   }
/*     */   
/*     */   public String getTipo() {
/*  32 */     return this.tipo;
/*     */   }
/*     */   
/*     */   public void setTipo(String tipo) {
/*  36 */     this.tipo = tipo;
/*     */   }
/*     */   
/*     */   public Employee getEmployee() {
/*  40 */     return this.employee;
/*     */   }
/*     */   
/*     */   public void setEmployee(Employee employee) {
/*  44 */     this.employee = employee;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getDescripcion() {
/*  49 */     return this.descripcion;
/*     */   }
/*     */   
/*     */   public void setDescripcion(String descripcion) {
/*  53 */     this.descripcion = descripcion;
/*     */   }
/*     */   
/*     */   public String getAbrev() {
/*  57 */     return this.abrev;
/*     */   }
/*     */   
/*     */   public void setAbrev(String abrev) {
/*  61 */     this.abrev = abrev;
/*     */   }
/*     */   
/*     */   public Dependency getDependency() {
/*  65 */     return this.dependency;
/*     */   }
/*     */   
/*     */   public void setDependency(Dependency dependency) {
/*  69 */     this.dependency = dependency;
/*     */   }
/*     */   
/*     */   public Date getFechaIni() {
/*  73 */     return this.fechaIni;
/*     */   }
/*     */   
/*     */   public void setFechaIni(Date fechaIni) {
/*  77 */     this.fechaIni = fechaIni;
/*     */   }
/*     */   
/*     */   public Date getFechaFin() {
/*  81 */     return this.fechaFin;
/*     */   }
/*     */   
/*     */   public void setFechaFin(Date fechaFin) {
/*  85 */     this.fechaFin = fechaFin;
/*     */   }
/*     */   
/*     */   public String getPeriodo() {
/*  89 */     return this.periodo;
/*     */   }
/*     */   
/*     */   public void setPeriodo(String periodo) {
/*  93 */     this.periodo = periodo;
/*     */   }
/*     */   
/*     */   public String getDocument() {
/*  97 */     return this.document;
/*     */   }
/*     */   
/*     */   public void setDocument(String documento) {
/* 101 */     this.document = documento;
/*     */   }
/*     */   
/*     */   public int getYears() {
/* 105 */     return this.v[0];
/*     */   }
/*     */   
/*     */   public int getMonths() {
/* 109 */     return this.v[1];
/*     */   }
/*     */   
/*     */   public int getDays() {
/* 113 */     return this.v[2];
/*     */   }
/*     */   
/*     */   public void init() {
/* 117 */     if (this.fechaIni == null) {
/* 118 */       this.v = vv;
/* 119 */     } else if (this.fechaFin != null) {
/* 120 */       this.v = XDate.getDateDifferenceInDDMMYYYY(this.fechaIni, this.fechaFin);
/*     */     } 
/*     */   }
/*     */   
/* 124 */   private int[] v = vv;
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/TiempoServicioDet.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */