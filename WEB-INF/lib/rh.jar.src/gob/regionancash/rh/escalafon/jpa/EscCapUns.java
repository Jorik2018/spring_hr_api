/*     */ package gob.regionancash.rh.escalafon.jpa;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.EmbeddedId;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.JoinColumn;
/*     */ import javax.persistence.JoinColumns;
/*     */ import javax.persistence.ManyToOne;
/*     */ import javax.persistence.Table;
/*     */ import org.isobit.directory.jpa.Dependency;
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "esc_cap_uns")
/*     */ public class EscCapUns
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @EmbeddedId
/*     */   protected EscCapUnsPK escCapUnsPK;
/*     */   @JoinColumn(name = "id_dep", referencedColumnName = "id_dep", insertable = false, updatable = false)
/*     */   @ManyToOne(optional = true)
/*     */   private Dependency orgDependencia;
/*     */   @Column(name = "nro_cargo")
/*     */   private Short nroCargo;
/*     */   @Column(name = "cargo")
/*     */   private String cargo;
/*     */   @Column(name = "total_necesario")
/*     */   private Short totalNecesario;
/*     */   @Column(name = "codigo")
/*     */   private String codigo;
/*     */   @Column(name = "previstos")
/*     */   private Short previstos;
/*     */   @Column(name = "nombrados")
/*     */   private Short nombrados;
/*     */   @Column(name = "contratados")
/*     */   private Short contratados;
/*     */   @Column(name = "vacantes")
/*     */   private Short vacantes;
/*     */   @Column(name = "observaciones")
/*     */   private String observaciones;
/*     */   @JoinColumn(name = "id_hist_cap", referencedColumnName = "id_hist_cap")
/*     */   @ManyToOne
/*     */   private EscHistoriaCap idHistCap;
/*     */   @JoinColumns({@JoinColumn(name = "id_nivel", referencedColumnName = "id_nivel", insertable = false, updatable = false), @JoinColumn(name = "tipo_cap", referencedColumnName = "tipo", insertable = false, updatable = false)})
/*     */   @ManyToOne(optional = false)
/*     */   private EscNivelRemunerativoUns escNivelRemunerativoUns;
/*     */   
/*     */   public Dependency getOrgDependencia() {
/*  52 */     return this.orgDependencia;
/*     */   }
/*     */   
/*     */   public void setOrgDependencia(Dependency orgDependencia) {
/*  56 */     this.orgDependencia = orgDependencia;
/*     */   }
/*     */ 
/*     */   
/*     */   public EscCapUns() {}
/*     */   
/*     */   public EscCapUns(EscCapUnsPK escCapUnsPK) {
/*  63 */     this.escCapUnsPK = escCapUnsPK;
/*     */   }
/*     */   
/*     */   public EscCapUns(int idCap, int idDep, boolean tipoCap) {
/*  67 */     this.escCapUnsPK = new EscCapUnsPK(idCap, idDep, tipoCap);
/*     */   }
/*     */   
/*     */   public EscCapUnsPK getEscCapUnsPK() {
/*  71 */     return this.escCapUnsPK;
/*     */   }
/*     */   
/*     */   public void setEscCapUnsPK(EscCapUnsPK escCapUnsPK) {
/*  75 */     this.escCapUnsPK = escCapUnsPK;
/*     */   }
/*     */   
/*     */   public Short getNroCargo() {
/*  79 */     return this.nroCargo;
/*     */   }
/*     */   
/*     */   public void setNroCargo(Short nroCargo) {
/*  83 */     this.nroCargo = nroCargo;
/*     */   }
/*     */   
/*     */   public String getCargo() {
/*  87 */     return this.cargo;
/*     */   }
/*     */   
/*     */   public void setCargo(String cargo) {
/*  91 */     this.cargo = cargo;
/*     */   }
/*     */   
/*     */   public Short getTotalNecesario() {
/*  95 */     return this.totalNecesario;
/*     */   }
/*     */   
/*     */   public void setTotalNecesario(Short totalNecesario) {
/*  99 */     this.totalNecesario = totalNecesario;
/*     */   }
/*     */   
/*     */   public String getCodigo() {
/* 103 */     return this.codigo;
/*     */   }
/*     */   
/*     */   public void setCodigo(String codigo) {
/* 107 */     this.codigo = codigo;
/*     */   }
/*     */   
/*     */   public Short getPrevistos() {
/* 111 */     return this.previstos;
/*     */   }
/*     */   
/*     */   public void setPrevistos(Short previstos) {
/* 115 */     this.previstos = previstos;
/*     */   }
/*     */   
/*     */   public Short getNombrados() {
/* 119 */     return this.nombrados;
/*     */   }
/*     */   
/*     */   public void setNombrados(Short nombrados) {
/* 123 */     this.nombrados = nombrados;
/*     */   }
/*     */   
/*     */   public Short getContratados() {
/* 127 */     return this.contratados;
/*     */   }
/*     */   
/*     */   public void setContratados(Short contratados) {
/* 131 */     this.contratados = contratados;
/*     */   }
/*     */   
/*     */   public Short getVacantes() {
/* 135 */     return this.vacantes;
/*     */   }
/*     */   
/*     */   public void setVacantes(Short vacantes) {
/* 139 */     this.vacantes = vacantes;
/*     */   }
/*     */   
/*     */   public String getObservaciones() {
/* 143 */     return this.observaciones;
/*     */   }
/*     */   
/*     */   public void setObservaciones(String observaciones) {
/* 147 */     this.observaciones = observaciones;
/*     */   }
/*     */   
/*     */   public EscHistoriaCap getIdHistCap() {
/* 151 */     return this.idHistCap;
/*     */   }
/*     */   
/*     */   public void setIdHistCap(EscHistoriaCap idHistCap) {
/* 155 */     this.idHistCap = idHistCap;
/*     */   }
/*     */   
/*     */   public EscNivelRemunerativoUns getEscNivelRemunerativoUns() {
/* 159 */     return this.escNivelRemunerativoUns;
/*     */   }
/*     */   
/*     */   public void setEscNivelRemunerativoUns(EscNivelRemunerativoUns escNivelRemunerativoUns) {
/* 163 */     this.escNivelRemunerativoUns = escNivelRemunerativoUns;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 168 */     int hash = 0;
/* 169 */     hash += (this.escCapUnsPK != null) ? this.escCapUnsPK.hashCode() : 0;
/* 170 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 176 */     if (!(object instanceof EscCapUns)) {
/* 177 */       return false;
/*     */     }
/* 179 */     EscCapUns other = (EscCapUns)object;
/* 180 */     if ((this.escCapUnsPK == null && other.escCapUnsPK != null) || (this.escCapUnsPK != null && !this.escCapUnsPK.equals(other.escCapUnsPK))) {
/* 181 */       return false;
/*     */     }
/* 183 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 188 */     return "org.jsuns.escalafon.jpa.EscCapUns[ escCapUnsPK=" + this.escCapUnsPK + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscCapUns.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */