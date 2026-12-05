/*     */ package gob.regionancash.hd.jpa;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.GeneratedValue;
/*     */ import javax.persistence.GenerationType;
/*     */ import javax.persistence.Id;
/*     */ import javax.persistence.JoinColumn;
/*     */ import javax.persistence.ManyToOne;
/*     */ import javax.persistence.Table;
/*     */ import javax.validation.constraints.NotNull;
/*     */ import javax.validation.constraints.Size;
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "per_nivel_remunerativo")
/*     */ public class PerNivelRemunerativo
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_nivel_r")
/*     */   private Integer idNivelR;
/*     */   @Column(name = "id_grupo_o")
/*     */   private Integer idGrupoO;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Size(min = 1, max = 30)
/*     */   @Column(name = "nivel")
/*     */   private String nivel;
/*     */   @Size(max = 100)
/*     */   @Column(name = "descripcion")
/*     */   private String description;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "id_nivel")
/*     */   private int idNivel;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "id_go")
/*     */   private int idGo;
/*     */   @JoinColumn(name = "id_categoria", referencedColumnName = "id_categoria")
/*     */   @ManyToOne
/*     */   private PerCategoriaDocente category;
/*     */   @JoinColumn(name = "id_dedicacion", referencedColumnName = "iddedicacion")
/*     */   @ManyToOne
/*     */   private PerDedicacion idDedicacion;
/*     */   
/*     */   public PerNivelRemunerativo() {}
/*     */   
/*     */   public PerNivelRemunerativo(Integer idNivelR) {
/*  55 */     this.idNivelR = idNivelR;
/*     */   }
/*     */   
/*     */   public PerNivelRemunerativo(Integer idNivelR, String nivel, int idNivel, int idGo) {
/*  59 */     this.idNivelR = idNivelR;
/*  60 */     this.nivel = nivel;
/*  61 */     this.idNivel = idNivel;
/*  62 */     this.idGo = idGo;
/*     */   }
/*     */   
/*     */   public Integer getIdNivelR() {
/*  66 */     return this.idNivelR;
/*     */   }
/*     */   
/*     */   public void setIdNivelR(Integer idNivelR) {
/*  70 */     this.idNivelR = idNivelR;
/*     */   }
/*     */   
/*     */   public String getDescription() {
/*  74 */     return this.description;
/*     */   }
/*     */   
/*     */   public void setDescription(String description) {
/*  78 */     this.description = description;
/*     */   }
/*     */   
/*     */   public PerCategoriaDocente getCategory() {
/*  82 */     return this.category;
/*     */   }
/*     */   
/*     */   public void setCategory(PerCategoriaDocente category) {
/*  86 */     this.category = category;
/*     */   }
/*     */   
/*     */   public Integer getIdGrupoO() {
/*  90 */     return this.idGrupoO;
/*     */   }
/*     */   
/*     */   public void setIdGrupoO(Integer idGrupoO) {
/*  94 */     this.idGrupoO = idGrupoO;
/*     */   }
/*     */   
/*     */   public String getNivel() {
/*  98 */     return this.nivel;
/*     */   }
/*     */   
/*     */   public void setNivel(String nivel) {
/* 102 */     this.nivel = nivel;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getIdNivel() {
/* 108 */     return this.idNivel;
/*     */   }
/*     */   
/*     */   public void setIdNivel(int idNivel) {
/* 112 */     this.idNivel = idNivel;
/*     */   }
/*     */   
/*     */   public int getIdGo() {
/* 116 */     return this.idGo;
/*     */   }
/*     */   
/*     */   public void setIdGo(int idGo) {
/* 120 */     this.idGo = idGo;
/*     */   }
/*     */   
/*     */   public PerCategoriaDocente getIdCategoria() {
/* 124 */     return this.category;
/*     */   }
/*     */   
/*     */   public void setIdCategoria(PerCategoriaDocente idCategoria) {
/* 128 */     this.category = idCategoria;
/*     */   }
/*     */   
/*     */   public PerDedicacion getIdDedicacion() {
/* 132 */     return this.idDedicacion;
/*     */   }
/*     */   
/*     */   public void setIdDedicacion(PerDedicacion idDedicacion) {
/* 136 */     this.idDedicacion = idDedicacion;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 141 */     int hash = 0;
/* 142 */     hash += (this.idNivelR != null) ? this.idNivelR.hashCode() : 0;
/* 143 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 149 */     if (!(object instanceof PerNivelRemunerativo)) {
/* 150 */       return false;
/*     */     }
/* 152 */     PerNivelRemunerativo other = (PerNivelRemunerativo)object;
/* 153 */     if ((this.idNivelR == null && other.idNivelR != null) || (this.idNivelR != null && !this.idNivelR.equals(other.idNivelR))) {
/* 154 */       return false;
/*     */     }
/* 156 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 161 */     return "gob.regionancash.hd.jpa.PerNivelRemunerativo[ idNivelR=" + this.idNivelR + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/hd/jpa/PerNivelRemunerativo.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */