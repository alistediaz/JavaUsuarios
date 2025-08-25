-- Table: public.Phone

-- DROP TABLE IF EXISTS public."Phone";

CREATE TABLE IF NOT EXISTS public."Phone"
(
    id bigint NOT NULL GENERATED ALWAYS AS IDENTITY ( INCREMENT 1 START 1 MINVALUE 1 MAXVALUE 9223372036854775807 CACHE 1 ),
    country_code character varying(2) COLLATE pg_catalog."default",
    city_code integer,
    "number" integer,
    usuario_id bigint NOT NULL,
    CONSTRAINT "Phone_pkey" PRIMARY KEY (id),
    CONSTRAINT usuario_id FOREIGN KEY (usuario_id)
        REFERENCES public."Usuario" (id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
)