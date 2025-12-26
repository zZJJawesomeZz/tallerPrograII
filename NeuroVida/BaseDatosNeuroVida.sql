--
-- PostgreSQL database dump
--

\restrict yXnb4omV3Rs1RrZyAkOZ1OjPUcYjeTUBujBhoVRLI8WeXcmd72tg8jj2gJpemyQ

-- Dumped from database version 18.1
-- Dumped by pg_dump version 18.1

-- Started on 2025-12-23 08:55:49

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- TOC entry 219 (class 1259 OID 16411)
-- Name: categoria; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.categoria (
    "ID_categoria" integer CONSTRAINT "Categoria_ID_categoria_not_null" NOT NULL,
    nombre character varying(50) CONSTRAINT "Categoria_nombre_not_null" NOT NULL
);


ALTER TABLE public.categoria OWNER TO postgres;

--
-- TOC entry 220 (class 1259 OID 16421)
-- Name: departamento; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.departamento (
    "ID_departamento" integer CONSTRAINT "Departamento_ID_departamento_not_null" NOT NULL,
    nombre character varying(50) CONSTRAINT "Departamento_nombre_not_null" NOT NULL
);


ALTER TABLE public.departamento OWNER TO postgres;

--
-- TOC entry 222 (class 1259 OID 16446)
-- Name: equipo; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.equipo (
    "ID_equipo " integer CONSTRAINT "Equipo_ID_equipo _not_null" NOT NULL,
    nombre character varying(50) CONSTRAINT "Equipo_nombre_not_null" NOT NULL,
    "costo_compra_USD" double precision CONSTRAINT "Equipo_valor_compra_not_null" NOT NULL,
    fecha_compra date CONSTRAINT "Equipo_fecha_compra_not_null" NOT NULL,
    vida_util_annos integer CONSTRAINT "Equipo_vida_util_not_null" NOT NULL,
    "ID_categoria" integer CONSTRAINT "Equipo_ID_categoria_not_null" NOT NULL,
    "ID_departamento" integer CONSTRAINT "Equipo_ID_departamento_not_null" NOT NULL,
    "ID_persona" integer CONSTRAINT "Equipo_ID_persona_not_null" NOT NULL,
    estado character varying(20) CONSTRAINT "Equipo_estado_not_null" NOT NULL,
    CONSTRAINT estado_equipo CHECK (((estado)::text = ANY ((ARRAY['operativo'::character varying, 'mantenimiento'::character varying, 'baja'::character varying])::text[])))
);


ALTER TABLE public.equipo OWNER TO postgres;

--
-- TOC entry 224 (class 1259 OID 16493)
-- Name: historialCustodia; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public."historialCustodia" (
    "ID_historial_custodia" integer CONSTRAINT "HistorialCustodia_ID_historial_custodia_not_null" NOT NULL,
    fecha_asignacion date CONSTRAINT "HistorialCustodia_fecha_asignacion_not_null" NOT NULL,
    fecha_fin_asignacion date CONSTRAINT "HistorialCustodia_fecha_fin_asignacion_not_null" NOT NULL,
    "ID_equipo" integer CONSTRAINT "HistorialCustodia_ID_equipo_not_null" NOT NULL,
    "ID_persona" integer CONSTRAINT "HistorialCustodia_ID_persona_not_null" NOT NULL
);


ALTER TABLE public."historialCustodia" OWNER TO postgres;

--
-- TOC entry 227 (class 1259 OID 16543)
-- Name: incidencia; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.incidencia (
    "ID_incidencia" integer CONSTRAINT "Incidencia_ID_incidencia_not_null" NOT NULL,
    fecha_reporte date CONSTRAINT "Incidencia_fecha_reporte_not_null" NOT NULL,
    descripcion text CONSTRAINT "Incidencia_descripcion_not_null" NOT NULL,
    fecha_inicio_reparacion date CONSTRAINT "Incidencia_fecha_inicio_reparacion_not_null" NOT NULL,
    fecha_fin_reparacion date CONSTRAINT "Incidencia_fecha_fin_reparacion_not_null" NOT NULL,
    costo double precision CONSTRAINT "Incidencia_costo_not_null" NOT NULL,
    "ID_equipo" integer CONSTRAINT "Incidencia_ID_equipo_not_null" NOT NULL,
    "ID_persona" integer CONSTRAINT "Incidencia_ID_persona_not_null" NOT NULL
);


ALTER TABLE public.incidencia OWNER TO postgres;

--
-- TOC entry 226 (class 1259 OID 16529)
-- Name: logSistema; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public."logSistema" (
    "ID_log_sistema" integer CONSTRAINT "LogSistema_ID_log_sistema_not_null" NOT NULL,
    fecha_hora timestamp without time zone CONSTRAINT "LogSistema_fecha_hora_not_null" NOT NULL,
    accion text CONSTRAINT "LogSistema_accion_not_null" NOT NULL,
    "ID_usuario" integer CONSTRAINT "LogSistema_ID_usuario_not_null" NOT NULL
);


ALTER TABLE public."logSistema" OWNER TO postgres;

--
-- TOC entry 223 (class 1259 OID 16475)
-- Name: mantenimiento; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.mantenimiento (
    "ID_mantenimiento" integer CONSTRAINT "Mantenimiento_ID_mantenimiento_not_null" NOT NULL,
    fecha_programanda date CONSTRAINT "Mantenimiento_fecha_programanda_not_null" NOT NULL,
    tipo character varying(20) CONSTRAINT "Mantenimiento_tipo_not_null" NOT NULL,
    descripcion text CONSTRAINT "Mantenimiento_descripcion_not_null" NOT NULL,
    costo double precision CONSTRAINT "Mantenimiento_costo_not_null" NOT NULL,
    "ID_equipo" integer CONSTRAINT "Mantenimiento_ID_equipo_not_null" NOT NULL,
    estado character varying(20),
    CONSTRAINT estado_mantenimiento CHECK (((estado)::text = ANY ((ARRAY['pendiente'::character varying, 'completado'::character varying, 'cancelado'::character varying])::text[])))
);


ALTER TABLE public.mantenimiento OWNER TO postgres;

--
-- TOC entry 221 (class 1259 OID 16431)
-- Name: persona; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.persona (
    "ID_persona" integer CONSTRAINT "Persona_ID_persona_not_null" NOT NULL,
    nombre_completo character varying(50) CONSTRAINT "Persona_nombre_not_null" NOT NULL,
    "CI" integer CONSTRAINT "Persona_CI_not_null" NOT NULL,
    cargo character varying(50),
    "ID_departamento" integer CONSTRAINT "Persona_ID_departamento_not_null" NOT NULL
);


ALTER TABLE public.persona OWNER TO postgres;

--
-- TOC entry 225 (class 1259 OID 16513)
-- Name: usuario; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.usuario (
    "ID_usuario" integer CONSTRAINT "Usuario_ID_usuario_not_null" NOT NULL,
    username character varying(50) CONSTRAINT "Usuario_username_not_null" NOT NULL,
    password character varying(20) CONSTRAINT "Usuario_password_not_null" NOT NULL,
    rol character varying(20) CONSTRAINT "Usuario_rol_not_null" NOT NULL,
    "ID_persona" integer CONSTRAINT "Usuario_ID_persona_not_null" NOT NULL,
    CONSTRAINT check_rol_valido CHECK (((rol)::text = ANY ((ARRAY['Administrador'::character varying, 'Tecnico'::character varying, 'Medico'::character varying, 'Auditor'::character varying])::text[])))
);


ALTER TABLE public.usuario OWNER TO postgres;

--
-- TOC entry 4954 (class 0 OID 16411)
-- Dependencies: 219
-- Data for Name: categoria; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.categoria ("ID_categoria", nombre) FROM stdin;
1	Diagnóstico funcional neurofisiológico
2	Diagnóstico por imagen
3	Diagnóstico funcional cardiovascular
4	Soporte vital
\.


--
-- TOC entry 4955 (class 0 OID 16421)
-- Dependencies: 220
-- Data for Name: departamento; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.departamento ("ID_departamento", nombre) FROM stdin;
1	Cardiología
2	Neurología
3	Diagnóstico por imagen
4	Administración
\.


--
-- TOC entry 4957 (class 0 OID 16446)
-- Dependencies: 222
-- Data for Name: equipo; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.equipo ("ID_equipo ", nombre, "costo_compra_USD", fecha_compra, vida_util_annos, "ID_categoria", "ID_departamento", "ID_persona", estado) FROM stdin;
1	Electroencefalógrafo	20000	2023-01-26	10	1	2	1	operativo
2	Resonancia magnética	105000	2023-02-17	12	2	3	3	operativo
\.


--
-- TOC entry 4959 (class 0 OID 16493)
-- Dependencies: 224
-- Data for Name: historialCustodia; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public."historialCustodia" ("ID_historial_custodia", fecha_asignacion, fecha_fin_asignacion, "ID_equipo", "ID_persona") FROM stdin;
1	2023-04-10	2023-12-20	1	1
\.


--
-- TOC entry 4962 (class 0 OID 16543)
-- Dependencies: 227
-- Data for Name: incidencia; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.incidencia ("ID_incidencia", fecha_reporte, descripcion, fecha_inicio_reparacion, fecha_fin_reparacion, costo, "ID_equipo", "ID_persona") FROM stdin;
1	2023-08-24	Se detectó un cable defectuoso en el encefalógrafo	2023-09-02	2023-09-03	50	1	2
\.


--
-- TOC entry 4961 (class 0 OID 16529)
-- Dependencies: 226
-- Data for Name: logSistema; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public."logSistema" ("ID_log_sistema", fecha_hora, accion, "ID_usuario") FROM stdin;
1	2023-10-15 00:00:00	Se borró una fila de la Tabla Usuario	4
\.


--
-- TOC entry 4958 (class 0 OID 16475)
-- Dependencies: 223
-- Data for Name: mantenimiento; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.mantenimiento ("ID_mantenimiento", fecha_programanda, tipo, descripcion, costo, "ID_equipo", estado) FROM stdin;
1	2023-11-15	calibracion	Se calibró la lámpara de la resonancia magnética	20	2	completado
\.


--
-- TOC entry 4956 (class 0 OID 16431)
-- Dependencies: 221
-- Data for Name: persona; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.persona ("ID_persona", nombre_completo, "CI", cargo, "ID_departamento") FROM stdin;
1	Hugo	7718972	Médico	1
2	Luis	6718982	Técnico	2
3	Teresa	5778882	Médico	3
4	Carla	1919982	Administración	4
\.


--
-- TOC entry 4960 (class 0 OID 16513)
-- Dependencies: 225
-- Data for Name: usuario; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.usuario ("ID_usuario", username, password, rol, "ID_persona") FROM stdin;
1	huguito81	qwer123	Medico	1
2	luisbin	sds2@12	Tecnico	2
3	TereRos	qewr5678	Medico	3
4	CarCal	1234567	Administrador	4
\.


--
-- TOC entry 4781 (class 2606 OID 16420)
-- Name: categoria Categoria_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.categoria
    ADD CONSTRAINT "Categoria_pkey" PRIMARY KEY ("ID_categoria");


--
-- TOC entry 4783 (class 2606 OID 16430)
-- Name: departamento Departamento_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.departamento
    ADD CONSTRAINT "Departamento_pkey" PRIMARY KEY ("ID_departamento");


--
-- TOC entry 4787 (class 2606 OID 16459)
-- Name: equipo Equipo_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.equipo
    ADD CONSTRAINT "Equipo_pkey" PRIMARY KEY ("ID_equipo ");


--
-- TOC entry 4791 (class 2606 OID 16502)
-- Name: historialCustodia HistorialCustodia_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public."historialCustodia"
    ADD CONSTRAINT "HistorialCustodia_pkey" PRIMARY KEY ("ID_historial_custodia");


--
-- TOC entry 4797 (class 2606 OID 16557)
-- Name: incidencia Incidencia_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.incidencia
    ADD CONSTRAINT "Incidencia_pkey" PRIMARY KEY ("ID_incidencia");


--
-- TOC entry 4795 (class 2606 OID 16537)
-- Name: logSistema LogSistema_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public."logSistema"
    ADD CONSTRAINT "LogSistema_pkey" PRIMARY KEY ("ID_log_sistema");


--
-- TOC entry 4789 (class 2606 OID 16487)
-- Name: mantenimiento Mantenimiento_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.mantenimiento
    ADD CONSTRAINT "Mantenimiento_pkey" PRIMARY KEY ("ID_mantenimiento");


--
-- TOC entry 4785 (class 2606 OID 16439)
-- Name: persona Persona_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.persona
    ADD CONSTRAINT "Persona_pkey" PRIMARY KEY ("ID_persona");


--
-- TOC entry 4793 (class 2606 OID 16523)
-- Name: usuario Usuario_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.usuario
    ADD CONSTRAINT "Usuario_pkey" PRIMARY KEY ("ID_usuario");


--
-- TOC entry 4799 (class 2606 OID 16460)
-- Name: equipo ID_categoria_FK; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.equipo
    ADD CONSTRAINT "ID_categoria_FK" FOREIGN KEY ("ID_categoria") REFERENCES public.categoria("ID_categoria");


--
-- TOC entry 4800 (class 2606 OID 16465)
-- Name: equipo ID_departamento_FK; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.equipo
    ADD CONSTRAINT "ID_departamento_FK" FOREIGN KEY ("ID_departamento") REFERENCES public.departamento("ID_departamento");


--
-- TOC entry 4798 (class 2606 OID 16441)
-- Name: persona ID_departamento_FK; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.persona
    ADD CONSTRAINT "ID_departamento_FK" FOREIGN KEY ("ID_departamento") REFERENCES public.departamento("ID_departamento") NOT VALID;


--
-- TOC entry 4803 (class 2606 OID 16503)
-- Name: historialCustodia ID_equipo_FK; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public."historialCustodia"
    ADD CONSTRAINT "ID_equipo_FK" FOREIGN KEY ("ID_equipo") REFERENCES public.equipo("ID_equipo ");


--
-- TOC entry 4802 (class 2606 OID 16488)
-- Name: mantenimiento ID_equipo_FK; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.mantenimiento
    ADD CONSTRAINT "ID_equipo_FK" FOREIGN KEY ("ID_equipo") REFERENCES public.equipo("ID_equipo ");


--
-- TOC entry 4801 (class 2606 OID 16470)
-- Name: equipo ID_persona_FK; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.equipo
    ADD CONSTRAINT "ID_persona_FK" FOREIGN KEY ("ID_persona") REFERENCES public.persona("ID_persona");


--
-- TOC entry 4804 (class 2606 OID 16508)
-- Name: historialCustodia ID_persona_FK; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public."historialCustodia"
    ADD CONSTRAINT "ID_persona_FK" FOREIGN KEY ("ID_persona") REFERENCES public.persona("ID_persona");


--
-- TOC entry 4805 (class 2606 OID 16524)
-- Name: usuario ID_persona_FK; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.usuario
    ADD CONSTRAINT "ID_persona_FK" FOREIGN KEY ("ID_persona") REFERENCES public.persona("ID_persona");


--
-- TOC entry 4806 (class 2606 OID 16538)
-- Name: logSistema ID_usuario_FK; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public."logSistema"
    ADD CONSTRAINT "ID_usuario_FK" FOREIGN KEY ("ID_usuario") REFERENCES public.usuario("ID_usuario");


-- Completed on 2025-12-23 08:55:49

--
-- PostgreSQL database dump complete
--

\unrestrict yXnb4omV3Rs1RrZyAkOZ1OjPUcYjeTUBujBhoVRLI8WeXcmd72tg8jj2gJpemyQ

